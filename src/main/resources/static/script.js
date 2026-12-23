const form = document.getElementById('form-cv');

		form.addEventListener('click', (event) => {
			const btnAgregar = event.target.closest('.btn-agregar');
			if (btnAgregar) {
				agregarBloque(btnAgregar.dataset.target);
				return;
			}

			const btnEliminar = event.target.closest('.btn-eliminar');
			if (btnEliminar) {
				const bloque = btnEliminar.closest('.item-bloque');
				const contenedor = bloque.closest('[data-lista]');
				bloque.remove();
				reindexarBloques(contenedor, contenedor.dataset.lista);
			}
		});

		function agregarBloque(nombreLista) {
			const contenedor = document.getElementById(`lista-${nombreLista}`);
			const template = document.getElementById(`tpl-${nombreLista}`);
			const nuevoIndice = contenedor.querySelectorAll('.item-bloque').length;
			const html = template.innerHTML.replaceAll('__INDEX__', nuevoIndice);
			contenedor.insertAdjacentHTML('beforeend', html);
		}

		function reindexarBloques(contenedor, nombreLista) {
			const bloques = contenedor.querySelectorAll('.item-bloque');
			const regexName = new RegExp(`^${nombreLista}\\[\\d+\\]`);
			const regexId = new RegExp(`^${nombreLista}-\\d+-`);

			bloques.forEach((bloque, index) => {
				bloque.querySelectorAll('[name]').forEach((el) => {
					el.name = el.name.replace(regexName, `${nombreLista}[${index}]`);
				});
				bloque.querySelectorAll('[id]').forEach((el) => {
					el.id = el.id.replace(regexId, `${nombreLista}-${index}-`);
				});
				bloque.querySelectorAll('label[for]').forEach((el) => {
					el.htmlFor = el.htmlFor.replace(regexId, `${nombreLista}-${index}-`);
				});
			});
		}